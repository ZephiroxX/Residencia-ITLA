package org.netbeans.lib.awtextra;

import java.awt.Dimension;
import java.awt.Point;

/**
 * Restricciones (posicion y tamano) para {@link AbsoluteLayout}.
 * Implementacion propia compatible con la que genera el editor de NetBeans,
 * para que el proyecto compile sin depender de librerias externas.
 */
public class AbsoluteConstraints implements java.io.Serializable {

    private static final long serialVersionUID = 5261460716622152494L;

    public int x;
    public int y;
    public int width = -1;
    public int height = -1;

    public AbsoluteConstraints(Point pos) {
        this(pos.x, pos.y);
    }

    public AbsoluteConstraints(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public AbsoluteConstraints(Point pos, Dimension size) {
        this.x = pos.x;
        this.y = pos.y;
        if (size != null) {
            this.width = size.width;
            this.height = size.height;
        }
    }

    public AbsoluteConstraints(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Point getPosition() {
        return new Point(x, y);
    }

    public Dimension getSize() {
        return new Dimension(width, height);
    }

    @Override
    public String toString() {
        return super.toString() + " [x=" + x + ", y=" + y
                + ", width=" + width + ", height=" + height + "]";
    }
}
