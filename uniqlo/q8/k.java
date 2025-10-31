package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28225a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28226b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28227c;

    public /* synthetic */ k(o oVar, String str, int i10) {
        this.f28225a = i10;
        this.f28226b = oVar;
        this.f28227c = str;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28225a;
        String memberId = this.f28227c;
        o this$0 = this.f28226b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(memberId, "$memberId");
                this$0.f28243a.i(memberId);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.q(memberId);
                return;
        }
    }
}
