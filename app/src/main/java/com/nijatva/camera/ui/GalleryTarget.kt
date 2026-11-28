package com.nijatva.camera.ui

/**
 * Which app the thumbnail opens.
 *
 * AUTO asks the suite's own gallery first and falls back to whatever the system would use,
 * which is the behaviour people expect on a phone that has no Nijatva Gallery installed.
 * The package list is here, as data, so the fallback order can be tested.
 */
enum class GalleryTarget(val label: String) {
    AUTO("Auto"),
    NIJATVA_GALLERY("Nijatva Gallery"),
    PHOTOS("Google Photos"),
    SYSTEM("System viewer"),
    ;

    companion object {
        fun next(current: GalleryTarget): GalleryTarget {
            val values = values()
            return values[(current.ordinal + 1) % values.size]
        }

        /** Packages to try, in order. Empty means "let the system choose". */
        fun packages(target: GalleryTarget): List<String> = when (target) {
            AUTO -> listOf(PKG_NIJATVA, PKG_PHOTOS)
            NIJATVA_GALLERY -> listOf(PKG_NIJATVA)
            PHOTOS -> listOf(PKG_PHOTOS)
            SYSTEM -> emptyList()
        }

        const val PKG_NIJATVA = "com.nijatva.gallery"
        const val PKG_PHOTOS = "com.google.android.apps.photos"
    }
}
