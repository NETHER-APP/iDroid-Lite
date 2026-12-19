// SPDX-License-Identifier: GPL-3.0-or-later

package dev.idroid.panel;

/** Refresh-rate ceilings for constrained Vulkan paths. No Android APIs are needed here. */
final class GpuPerformancePolicy {
    private GpuPerformancePolicy() { }

    /**
     * Reduced-floor paths stay at 60 Hz. A full-floor PanVK run on Mali-G57 is also capped:
     * passing the feature floor does not give a two-core GPU the budget for 90/120 Hz.
     * A zero result means the display's native rate may be used.
     */
    static int refreshCeilingHz(boolean smallFloor, boolean panvk, boolean maliG57) {
        return smallFloor || (panvk && maliG57) ? 60 : 0;
    }
}
