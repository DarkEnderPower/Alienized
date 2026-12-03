package com.darkenderpower.alienized.foundation.ui.utils;

public class Area {

    private int x;
    private int y;
    private int width;
    private int height;

    public Area(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Area() {
        this(0, 0, 0, 0);
    }

    public Area(int width, int height) {
        this(0, 0, width, height);
    }

    public Area(Area a) {
        this(a.getX(), a.getY(), a.getWidth(), a.getHeight());
    }

    public Area(Point p) {
        this(p.getX(), p.getY(), 0, 0);
    }

    public Area(Dimension d) {
        this(d.getWidth(), d.getHeight());
    }

    public Area(Point p, Dimension d) {
        this(p.getX(), p.getY(), d.getWidth(), d.getHeight());
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Point getCenter() {
        return new Point(x + width / 2, y + height / 2);
    }

    public Area getBounds() {
        return new Area(this);
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setLocation(Point p) {
        setLocation(p.getX(), p.getY());
    }

    public void setSize(Dimension d) {
        setSize(d.getWidth(), d.getHeight());
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setBounds(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void setBounds(Area a) {
        setBounds(a.getX(), a.getY(), a.getWidth(), a.getHeight());
    }

    public Point getLocation() {
        return new Point(x, y);
    }

    public Dimension getSize() {
        return new Dimension(width, height);
    }

    public void translate(Point p) {
        translate(p.getX(), p.getY());
    }

    public void translate(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public boolean contains(int X, int Y) {
        int w = this.width;
        int h = this.height;
        if (w < 0  || h < 0) {
            return false;
        }

        int x = this.x;
        int y = this.y;
        if (X < x || Y < y) {
            return false;
        }
        w += x;
        h += y;

        return ((w < x || w > X) &&
                (h < y || h > Y));

    }

    public boolean contains(Point p) {
        return contains(p.getX(), p.getY());
    }

    public boolean interact(Area r) {
        int tw = this.width;
        int th = this.height;
        int rw = r.width;
        int rh = r.height;
        if (rw <= 0 || rh <= 0 || tw <= 0 || th <= 0) {
            return false;
        }
        int tx = this.x;
        int ty = this.y;
        int rx = r.x;
        int ry = r.y;
        rw += rx;
        rh += ry;
        tw += tx;
        th += ty;

        return ((rw < rx || rw > tx) &&
                (rh < ry || rh > ty) &&
                (tw < tx || tw > rx) &&
                (th < ty || th > ry));
    }

    public Area intersection(Area r) {
        int tx1 = this.x;
        int ty1 = this.y;
        int rx1 = r.x;
        int ry1 = r.y;
        int tx2 = tx1; tx2 += this.width;
        int ty2 = ty1; ty2 += this.height;
        int rx2 = rx1; rx2 += r.width;
        int ry2 = ry1; ry2 += r.height;
        if (tx1 < rx1) tx1 = rx1;
        if (ty1 < ry1) ty1 = ry1;
        if (tx2 > rx2) tx2 = rx2;
        if (ty2 > ry2) ty2 = ry2;
        tx2 -= tx1;
        ty2 -= ty1;

        return new Area(tx1, ty1,  tx2,  ty2);
    }

    public Area union(Area r) {
        int tx2 = this.width;
        int ty2 = this.height;
        if (tx2 < 0 || ty2 < 0) {
            return new Area(r);
        }
        int rx2 = r.width;
        int ry2 = r.height;
        if (rx2 < 0 || ry2 < 0) {
            return new Area(this);
        }
        int tx1 = this.x;
        int ty1 = this.y;
        tx2 += tx1;
        ty2 += ty1;
        int rx1 = r.x;
        int ry1 = r.y;
        rx2 += rx1;
        ry2 += ry1;
        if (tx1 > rx1) tx1 = rx1;
        if (ty1 > ry1) ty1 = ry1;
        if (tx2 < rx2) tx2 = rx2;
        if (ty2 < ry2) ty2 = ry2;
        tx2 -= tx1;
        ty2 -= ty1;

        return new Area(tx1, ty1,  tx2,  ty2);
    }

    public void grow(int v, int h) {
        x -= v;
        width += v * 2;
        y -= h;
        height += h * 2;
    }

    public void shrink(int v, int h) {
        x += v;
        width -= v * 2;
        y += h;
        height -= h * 2;
    }

    @Override
    public String toString() {
        return "x: " + x + " y: " + y + " width: " + width + " height: " + height;
    }

}
