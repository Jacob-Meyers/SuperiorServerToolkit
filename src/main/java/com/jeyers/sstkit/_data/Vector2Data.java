package com.jeyers.sstkit._data;

import java.text.DecimalFormat;

///
/// Created by Jacob Meyers (TeamJEM)
/// File Created 3/16/2026
/// Last Edit    3/16/2026
///

public class Vector2Data {
    public double x;
    public double y;

    public Vector2Data(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void round() {
        this.x = Math.round(this.x);
        this.y = Math.round(this.y);
    }

    public static String vector2ToString(Vector2Data in, String separator) {
        DecimalFormat decimalFormat = new DecimalFormat("0.######");
        return decimalFormat.format(in.x)
                + separator
                + decimalFormat.format(in.y);
    }
}