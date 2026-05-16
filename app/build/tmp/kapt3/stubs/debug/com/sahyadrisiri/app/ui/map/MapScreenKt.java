package com.sahyadrisiri.app.ui.map;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a \u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u001a>\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007\u001a*\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0017\u0010\u0018\u001a\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001d"}, d2 = {"SAHYADRI_CENTER", "Lcom/google/android/gms/maps/model/LatLng;", "MapScreen", "", "onReportClick", "Lkotlin/Function0;", "viewModel", "Lcom/sahyadrisiri/app/ui/map/MapViewModel;", "ReportDetailCard", "report", "Lcom/sahyadrisiri/app/data/model/WaterReport;", "isOwner", "", "onDismiss", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "StatChip", "label", "", "value", "color", "Landroidx/compose/ui/graphics/Color;", "StatChip-mxwnekA", "(Ljava/lang/String;Ljava/lang/String;J)V", "healthColorHue", "", "score", "", "app_debug"})
public final class MapScreenKt {
    @org.jetbrains.annotations.NotNull()
    private static final com.google.android.gms.maps.model.LatLng SAHYADRI_CENTER = null;
    
    @androidx.compose.runtime.Composable()
    public static final void MapScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onReportClick, @org.jetbrains.annotations.NotNull()
    com.sahyadrisiri.app.ui.map.MapViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ReportDetailCard(@org.jetbrains.annotations.NotNull()
    com.sahyadrisiri.app.data.model.WaterReport report, boolean isOwner, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDelete, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    /**
     * Convert health score 0-100 → BitmapDescriptorFactory hue 0-360
     */
    private static final float healthColorHue(double score) {
        return 0.0F;
    }
}