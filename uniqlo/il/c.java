package il;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ms.j;

/* compiled from: MembershipUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f17066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f17068c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, boolean z10, boolean z11, boolean z12) {
        super(0);
        this.f17066a = bVar;
        this.f17067b = z10;
        this.f17068c = z11;
        this.f17069d = z12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f17066a.H(this.f17067b, this.f17068c, this.f17069d);
        return Unit.f21786a;
    }
}
