package org.delcom.pam_p4_ifs23032.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Plants(path = "plants"),
        PlantsAdd(path = "plants/add"),

        PlantsDetail(path = "plants/{plantId}"),
        PlantsEdit(path = "plants/{plantId}/edit"),

        RumahAdat(path = "rumah-adat"),
        RumahAdatAdd(path = "rumah-adat/add"),
        RumahAdatDetail(path = "rumah-adat/{id}"),
        RumahAdatEdit(path = "rumah-adat/{id}/edit"),

    }
}