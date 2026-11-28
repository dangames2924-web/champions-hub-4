package com.champions;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ItemLore;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Menu de loja (bau de 6 linhas). Linhas 1-5: produtos; linha 6: navegacao. */
public class ShopMenu extends ChestMenu {
    private static final int PER_PAGE = 45;
    private final ServerPlayer player;
    private final Catalog.Node node;
    private final int page;
    private final List<Catalog.Node> trail;
    private final List<Object> content;

    private ShopMenu(int id, Inventory inv, Container c, ServerPlayer p, Catalog.Node node, int page,
                     List<Catalog.Node> trail, List<Object> content) {
        super(MenuType.GENERIC_9x6, id, inv, c, 6);
        this.player = p;
        this.node = node;
        this.page = page;
        this.trail = trail;
        this.content = content;
    }

    public static void open(ServerPlayer p, Catalog.Node node, int page, List<Catalog.Node> trail) {
        List<Object> content = new ArrayList<>();
        if (node.children != null) content.addAll(node.children);
        if (node.entries != null) {
            for (Catalog.Entry e : node.entries) {
                if (e.cmd != null || Catalog.item(e.item).isPresent()) content.add(e);
            }
        }
        int pages = Math.max(1, (content.size() + PER_PAGE - 1) / PER_PAGE);
        int pg = Math.max(0, Math.min(page, pages - 1));
        SimpleContainer c = new SimpleContainer(54);
        for (int i = 0; i < PER_PAGE; i++) {
            int idx = pg * PER_PAGE + i;
            if (idx >= content.size()) break;
            Object o = content.get(idx);
            if (o instanceof Catalog.Node n) c.setItem(i, named(icon(n.icon, Items.CHEST), "§e" + n.name, "§7Clique para abrir"));
            else if (o instanceof Catalog.Entry e) {
                ItemStack st = icon(e.item, null);
                if (st == null) st = icon("cobblemon:technical_machine", Items.BOOK);
                st.setCount(Math.max(1, Math.min(64, e.count)));
                c.setItem(i, named(st, "§f" + (e.label == null ? e.item : e.label), "§6" + e.cost + " VP", "§7Clique para comprar"));
            }
        }
        c.setItem(45, pg > 0 ? named(new ItemStack(Items.ARROW), "§aPágina anterior") : ItemStack.EMPTY);
        c.setItem(48, !trail.isEmpty() ? named(new ItemStack(Items.BARRIER), "§cVoltar") : ItemStack.EMPTY);
        c.setItem(49, named(new ItemStack(Items.EMERALD), "§6Saldo: " + ChampionsMod.eco.get(p.getUUID()) + " VP",
                "§7Página " + (pg + 1) + "/" + pages));
        c.setItem(53, pg < pages - 1 ? named(new ItemStack(Items.ARROW), "§aPróxima página") : ItemStack.EMPTY);
        final int fpg = pg;
        p.openMenu(new SimpleMenuProvider(
                (id, inv, pl) -> new ShopMenu(id, inv, c, p, node, fpg, trail, content),
                Component.literal(node.name)));
    }

    private static ItemStack icon(String id, Item fallback) {
        Optional<Item> it = Catalog.item(id);
        if (it.isPresent()) return new ItemStack(it.get());
        return fallback == null ? null : new ItemStack(fallback);
    }

    private static ItemStack named(ItemStack st, String name, String... lore) {
        st.set(DataComponents.CUSTOM_NAME, Component.literal(name));
        if (lore.length > 0) {
            List<Component> l = new ArrayList<>();
            for (String s : lore) l.add(Component.literal(s));
            st.set(DataComponents.LORE, new ItemLore(l));
        }
        return st;
    }

    @Override
    public void clicked(int slot, int button, ClickType type, Player p) {
        if (slot < 0 || slot >= 54 || !(p instanceof ServerPlayer sp) || sp != player) return;
        var server = sp.getServer();
        if (server == null) return;
        if (slot < PER_PAGE) {
            int idx = page * PER_PAGE + slot;
            if (idx >= content.size()) return;
            Object o = content.get(idx);
            if (o instanceof Catalog.Node n) {
                List<Catalog.Node> t = new ArrayList<>(trail);
                t.add(node);
                server.execute(() -> open(sp, n, 0, t));
            } else if (o instanceof Catalog.Entry e) {
                Shop.buy(server, sp, e);
                server.execute(() -> open(sp, node, page, trail));
            }
        } else if (slot == 45 && page > 0) {
            server.execute(() -> open(sp, node, page - 1, trail));
        } else if (slot == 53) {
            server.execute(() -> open(sp, node, page + 1, trail));
        } else if (slot == 48 && !trail.isEmpty()) {
            List<Catalog.Node> t = new ArrayList<>(trail);
            Catalog.Node parent = t.remove(t.size() - 1);
            server.execute(() -> open(sp, parent, 0, t));
        }
    }
}
