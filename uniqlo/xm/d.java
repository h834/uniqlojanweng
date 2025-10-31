package xm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: CameraPermissionDialogViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36230a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f36230a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        this.f36230a.f36232q.c(Boolean.valueOf(bool.booleanValue()));
        return Unit.f21786a;
    }
}
