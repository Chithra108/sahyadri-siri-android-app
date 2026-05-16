package com.sahyadrisiri.app.ui.report;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0006\u0010\u0011\u001a\u00020\rJ&\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001dJ\u0006\u0010#\u001a\u00020\rJ\u0012\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\'"}, d2 = {"Lcom/sahyadrisiri/app/ui/report/ReportViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/sahyadrisiri/app/data/repository/SahyadriRepository;", "(Lcom/sahyadrisiri/app/data/repository/SahyadriRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/sahyadrisiri/app/ui/report/ReportUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "fetchLocation", "context", "Landroid/content/Context;", "resetState", "reverseGeocode", "lat", "", "lng", "(Landroid/content/Context;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAnonymous", "v", "", "setClarity", "", "setFlow", "", "setHasSmell", "setPinCode", "setPollution", "setRiverName", "setVillageName", "submitReport", "updateAddressState", "address", "Landroid/location/Address;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReportViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.sahyadrisiri.app.data.repository.SahyadriRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.sahyadrisiri.app.ui.report.ReportUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.sahyadrisiri.app.ui.report.ReportUiState> uiState = null;
    
    @javax.inject.Inject()
    public ReportViewModel(@org.jetbrains.annotations.NotNull()
    com.sahyadrisiri.app.data.repository.SahyadriRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.sahyadrisiri.app.ui.report.ReportUiState> getUiState() {
        return null;
    }
    
    public final void setRiverName(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setVillageName(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setPinCode(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setClarity(int v) {
    }
    
    public final void setFlow(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setHasSmell(boolean v) {
    }
    
    public final void setPollution(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    public final void setAnonymous(boolean v) {
    }
    
    public final void clearError() {
    }
    
    public final void resetState() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    public final void fetchLocation(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    private final java.lang.Object reverseGeocode(android.content.Context context, double lat, double lng, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final void updateAddressState(android.location.Address address) {
    }
    
    public final void submitReport() {
    }
}