package c8;

import c8.t;
import kotlin.jvm.internal.Intrinsics;
import rk.u0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7271a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7272b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7273c;

    public /* synthetic */ s(Object obj, int i10, int i11) {
        this.f7271a = i11;
        this.f7273c = obj;
        this.f7272b = i10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f7271a;
        int i11 = this.f7272b;
        Object obj = this.f7273c;
        switch (i10) {
            case 0:
                t.a this$0 = (t.a) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f7284b.c(Integer.valueOf(i11 + 1));
                return;
            case 1:
                r8.n this$02 = (r8.n) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f29302p.edit().putInt("product_home_spinner_gender", i11).apply();
                this$02.f29306t.c(Integer.valueOf(i11));
                return;
            case 2:
                r8.t this$03 = (r8.t) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.u.edit().putInt("product_home_spinner_gender", i11).apply();
                this$03.f29422z.c(Integer.valueOf(i11));
                return;
            default:
                u0 this$04 = (u0) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                this$04.f29849y.g(i11);
                if ((!this$04.e0.isEmpty()) && i11 <= this$04.e0.size() && i11 > 0) {
                    this$04.f29849y.B(this$04.e0.get(i11 - 1).f1160a);
                    return;
                }
                return;
        }
    }
}
