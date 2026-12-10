package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.LayoutManager2;
import java.util.HashMap;
import java.util.Map;

/**
 * Layout de posicionamiento absoluto (el que usa NetBeans al elegir
 * "Absolute Layout"). Implementacion propia, sin dependencias externas.
 */
public class AbsoluteLayout implements LayoutManager2, java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private final Map<Component, AbsoluteConstraints> constraints = new HashMap<>();

    @Override
    public void addLayoutComponent(String name, Component comp) {
        throw new IllegalArgumentException("Use add(component, AbsoluteConstraints)");
    }

    @Override
    public void addLayoutComponent(Component comp, Object c) {
        if (!(c instanceof AbsoluteConstraints)) {
            throw new IllegalArgumentException("Las restricciones deben ser AbsoluteConstraints");
        }
        constraints.put(comp, (AbsoluteConstraints) c);
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraints.remove(comp);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        return calcular(parent, false);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return calcular(parent, true);
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public void layoutContainer(Container parent) {
        synchronized (parent.getTreeLock()) {
            for (Component comp : parent.getComponents()) {
                AbsoluteConstraints c = constraints.get(comp);
                if (c == null) {
                    continue;
                }
                Dimension pref = comp.getPreferredSize();
                int w = c.width == -1 ? pref.width : c.width;
                int h = c.height == -1 ? pref.height : c.height;
                comp.setBounds(c.x, c.y, w, h);
            }
        }
    }

    @Override
    public float getLayoutAlignmentX(Container parent) {
        return 0f;
    }

    @Override
    public float getLayoutAlignmentY(Container parent) {
        return 0f;
    }

    @Override
    public void invalidateLayout(Container target) {
    }

    private Dimension calcular(Container parent, boolean minimo) {
        synchronized (parent.getTreeLock()) {
            int maxW = 0;
            int maxH = 0;
            for (Component comp : parent.getComponents()) {
                AbsoluteConstraints c = constraints.get(comp);
                if (c == null) {
                    continue;
                }
                Dimension d = minimo ? comp.getMinimumSize() : comp.getPreferredSize();
                int w = c.width == -1 ? d.width : c.width;
                int h = c.height == -1 ? d.height : c.height;
                maxW = Math.max(maxW, c.x + w);
                maxH = Math.max(maxH, c.y + h);
            }
            return new Dimension(maxW, maxH);
        }
    }
}
