package ru.vsu.cg.gladkikh.graphics.rasterization;

@FunctionalInterface
public interface PixelDrawer {
    void drawPixel(int x, int y);
}