package dl;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ms.j;

/* compiled from: MaintenanceModeViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12004a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(1);
        this.f12004a = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        if (!bool.booleanValue()) {
            this.f12004a.f12010t.c(o1.f1589a);
        }
        return Unit.f21786a;
    }
}
