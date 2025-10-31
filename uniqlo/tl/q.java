package tl;

import an.o1;
import com.fastretailing.data.preferences.entity.StoreMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<StoreMode, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31760a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31761b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31762c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(j jVar, String str, String str2) {
        super(1);
        this.f31760a = jVar;
        this.f31761b = str;
        this.f31762c = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(StoreMode storeMode) {
        StoreMode it = storeMode;
        Intrinsics.checkNotNullParameter(it, "it");
        long startTime = it.getStartTime();
        j jVar = this.f31760a;
        if (startTime == 0) {
            jVar.R = Long.valueOf(jVar.f31740p.W4(this.f31761b, this.f31762c).getStartTime());
            jVar.D.c(o1.f1589a);
        } else {
            jVar.R = Long.valueOf(it.getStartTime());
            jVar.y();
        }
        return Unit.f21786a;
    }
}
