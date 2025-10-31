package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductRankingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i2 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f38664a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38665b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38666c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f38667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f38668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f38669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(p2 p2Var, String str, String str2, String str3, Boolean bool, Boolean bool2) {
        super(0);
        this.f38664a = p2Var;
        this.f38665b = str;
        this.f38666c = str2;
        this.f38667d = str3;
        this.f38668e = bool;
        this.f38669f = bool2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        p2 p2Var = this.f38664a;
        String str = this.f38665b;
        String str2 = this.f38666c;
        p2Var.E3(Boolean.FALSE, this.f38668e, this.f38669f, str, str2, this.f38667d);
        return Unit.f21786a;
    }
}
