package sn;

import ij.wp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: VerticalScollView.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f31295a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31296b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wp f31297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(q qVar, int i10, wp wpVar) {
        super(1);
        this.f31295a = qVar;
        this.f31296b = i10;
        this.f31297c = wpVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        int i10 = this.f31295a.f31270e.f31146b;
        if (num2 != null && num2.intValue() == i10 && this.f31296b > 1) {
            this.f31297c.F.c(1, true);
        }
        return Unit.f21786a;
    }
}
