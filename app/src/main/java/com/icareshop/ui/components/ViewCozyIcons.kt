package com.icareshop.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.materialIcon
import androidx.compose.material.icons.materialPath
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp


// --- OUTLINED VERSION ---
val Icons.Outlined.ViewCozy: ImageVector
    get() {
        if (_viewCozyOutlined != null) return _viewCozyOutlined!!
        _viewCozyOutlined = ImageVector.Builder(
            name = "Outlined.ViewCozy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f
        ).apply {
            path(fill = SolidColor(Color(0xFFE3E3E3))) {
                // Top Left Block
                moveTo(200f, 120f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(420f, 200f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(340f, 420f)
                horizontalLineTo(200f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(120f, 340f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(200f, 120f)
                close()
                // Hollow out the Top Left
                moveToRelative(0f, 80f)
                verticalLineToRelative(140f)
                horizontalLineToRelative(140f)
                verticalLineToRelative(-140f)
                horizontalLineTo(200f)
                close()

                // Bottom Left Block
                moveTo(200f, 540f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(420f, 620f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(340f, 840f)
                horizontalLineTo(200f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(120f, 760f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(200f, 540f)
                close()
                // Hollow out the Bottom Left
                moveToRelative(0f, 80f)
                verticalLineToRelative(140f)
                horizontalLineToRelative(140f)
                verticalLineToRelative(-140f)
                horizontalLineTo(200f)
                close()

                // Top Right Block
                moveTo(620f, 120f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(840f, 200f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(760f, 420f)
                horizontalLineTo(620f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(540f, 340f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(620f, 120f)
                close()
                // Hollow out the Top Right
                moveToRelative(0f, 80f)
                verticalLineToRelative(140f)
                horizontalLineToRelative(140f)
                verticalLineToRelative(-140f)
                horizontalLineTo(620f)
                close()

                // Bottom Right Block
                moveTo(620f, 540f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(840f, 620f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(760f, 840f)
                horizontalLineTo(620f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(540f, 760f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(620f, 540f)
                close()
                // Hollow out the Bottom Right
                moveToRelative(0f, 80f)
                verticalLineToRelative(140f)
                horizontalLineToRelative(140f)
                verticalLineToRelative(-140f)
                horizontalLineTo(620f)
                close()
            }
        }.build()
        return _viewCozyOutlined!!
    }

private var _viewCozyOutlined: ImageVector? = null

// --- FILLED VERSION ---
val Icons.Filled.ViewCozy: ImageVector
    get() {
        if (_viewCozyFilled != null) return _viewCozyFilled!!
        _viewCozyFilled = ImageVector.Builder(
            name = "Filled.ViewCozy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f
        ).apply {
            path(fill = SolidColor(Color(0xFFE3E3E3))) {
                // Top Left
                moveTo(200f, 420f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(120f, 340f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(200f, 120f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(420f, 200f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(340f, 420f)
                horizontalLineTo(200f)
                close()
                // Bottom Left
                moveTo(200f, 840f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(120f, 760f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(200f, 540f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(420f, 620f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(340f, 840f)
                horizontalLineTo(200f)
                close()
                // Top Right
                moveTo(620f, 420f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(540f, 340f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(620f, 120f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(840f, 200f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(760f, 420f)
                horizontalLineTo(620f)
                close()
                // Bottom Right
                moveTo(620f, 840f)
                quadToRelative(-33f, 0f, -56.5f, -23.5f)
                reflectiveQuadTo(540f, 760f)
                verticalLineToRelative(-140f)
                quadToRelative(0f, -33f, 23.5f, -56.5f)
                reflectiveQuadTo(620f, 540f)
                horizontalLineToRelative(140f)
                quadToRelative(33f, 0f, 56.5f, 23.5f)
                reflectiveQuadTo(840f, 620f)
                verticalLineToRelative(140f)
                quadToRelative(0f, 33f, -23.5f, 56.5f)
                reflectiveQuadTo(760f, 840f)
                horizontalLineTo(620f)
                close()
            }
        }.build()
        return _viewCozyFilled!!
    }

private var _viewCozyFilled: ImageVector? = null