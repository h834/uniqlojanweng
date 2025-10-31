package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28252b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28253c;

    public /* synthetic */ p0(t0 t0Var, String str, int i10) {
        this.f28251a = i10;
        this.f28252b = t0Var;
        this.f28253c = str;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28251a;
        String message = this.f28253c;
        t0 this$0 = this.f28252b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(message, "$id");
                this$0.f28267a.j0(message);
                return;
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(message, "$imageRatio");
                this$0.f28267a.f0(message);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(message, "$message");
                this$0.f28267a.X(message);
                return;
        }
    }
}
