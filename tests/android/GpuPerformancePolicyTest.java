// SPDX-License-Identifier: GPL-3.0-or-later

package dev.idroid.panel;

public final class GpuPerformancePolicyTest {
    private static void expect(int actual, int wanted, String label) {
        if (actual != wanted)
            throw new AssertionError(label + ": expected " + wanted + ", got " + actual);
    }

    public static void main(String[] args) {
        expect(GpuPerformancePolicy.refreshCeilingHz(false, false, false), 0,
                "normal system GPU keeps native refresh");
        expect(GpuPerformancePolicy.refreshCeilingHz(true, false, false), 60,
                "reduced-floor path is capped");
        expect(GpuPerformancePolicy.refreshCeilingHz(true, true, true), 60,
                "small-floor PanVK path is capped");
        expect(GpuPerformancePolicy.refreshCeilingHz(false, true, true), 60,
                "full-floor Mali-G57 PanVK is capped");
        expect(GpuPerformancePolicy.refreshCeilingHz(false, true, false), 0,
                "higher-end full-floor PanVK keeps native refresh");
        expect(GpuPerformancePolicy.refreshCeilingHz(false, false, true), 0,
                "Mali-G57 on a non-PanVK full-floor path is unchanged");
    }
}
