package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28198a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f28199b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28200c;

    public /* synthetic */ f(int i10, Object obj, boolean z10) {
        this.f28198a = i10;
        this.f28200c = obj;
        this.f28199b = z10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28198a;
        boolean z10 = this.f28199b;
        Object obj = this.f28200c;
        switch (i10) {
            case 0:
                o this$0 = (o) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.l(z10);
                return;
            default:
                p9.t this$02 = (p9.t) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.J.s(z10);
                this$02.E.c(Boolean.valueOf(z10));
                return;
        }
    }
}
