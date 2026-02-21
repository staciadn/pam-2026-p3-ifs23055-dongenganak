package org.delcom.pam_2026_p3_ifs23055_dongenganak.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Dongeng(path = "dongeng"),
        DongengDetail(path = "dongeng/{judul}"),
    }
}
