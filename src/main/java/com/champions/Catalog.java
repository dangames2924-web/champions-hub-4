package com.champions;

import com.google.gson.Gson;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;

/** Catalogo das lojas (config/champions_catalog.json). Entradas com item inexistente nao aparecem. */
public class Catalog {
    public static class Entry {
        public String item;       // id do item entregue com /give (ou so o icone, se tiver cmd)
        public String cmd;        // comando alternativo ({player} = comprador)
        public boolean asPlayer;  // executa o comando como o jogador (ex.: pokemonedit)
        public String label;
        public int cost;
        public int count = 1;
    }

    public static class Node {
        public String id;
        public String name;
        public String icon;
        public String dynamic;    // "mega_showdown": lista os itens Mega encontrados no jogo
        public List<Node> children = new ArrayList<>();
        public List<Entry> entries = new ArrayList<>();
    }

    static class Root { List<Node> nodes = new ArrayList<>(); }

    public List<Node> nodes = new ArrayList<>();

    void load() {
        try {
            Path p = Util.configFile("champions_catalog.json", "/champions_defaults/catalog.json");
            try (Reader r = Files.newBufferedReader(p)) {
                Root root = new Gson().fromJson(r, Root.class);
                if (root != null) nodes = root.nodes;
            }
            for (Node n : nodes) expand(n);
        } catch (Exception e) {
            ChampionsMod.LOG.error("Erro lendo champions_catalog.json", e);
        }
    }

    private void expand(Node n) {
        if ("mega_showdown".equals(n.dynamic)) n.entries = megaEntries();
        if (n.children != null) for (Node c : n.children) expand(c);
    }

    public Node find(String id) { return find(nodes, id); }

    private Node find(List<Node> l, String id) {
        if (l == null) return null;
        for (Node n : l) {
            if (id.equals(n.id)) return n;
            Node r = find(n.children, id);
            if (r != null) return r;
        }
        return null;
    }

    static Optional<Item> item(String id) {
        ResourceLocation rl = id == null ? null : ResourceLocation.tryParse(id);
        return rl == null ? Optional.empty() : BuiltInRegistries.ITEM.getOptional(rl);
    }

    private static boolean isMega(String path) {
        return path.endsWith("ite") || path.matches(".*ite_[xyz]") || path.startsWith("mega_bracelet")
                || path.equals("keystone") || path.equals("archie_anchor");
    }

    private List<Entry> megaEntries() {
        TreeSet<String> ids = new TreeSet<>();
        for (ResourceLocation rl : BuiltInRegistries.ITEM.keySet()) {
            if (rl.getNamespace().equals("mega_showdown") && isMega(rl.getPath())) ids.add(rl.toString());
        }
        List<Entry> out = new ArrayList<>();
        for (String id : ids) {
            String path = id.substring(id.indexOf(':') + 1);
            Entry e = new Entry();
            e.item = id;
            boolean tool = path.equals("keystone") || path.startsWith("mega_bracelet") || path.equals("archie_anchor");
            e.cost = tool ? 1000 : 1200;
            StringBuilder sb = new StringBuilder();
            for (String w : path.split("_")) {
                if (w.isEmpty()) continue;
                sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(' ');
            }
            e.label = sb.toString().trim();
            out.add(e);
        }
        return out;
    }
}
