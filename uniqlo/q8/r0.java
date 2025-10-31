package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28259a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28260b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28261c;

    public /* synthetic */ r0(t0 t0Var, String str, int i10) {
        this.f28259a = i10;
        this.f28260b = t0Var;
        this.f28261c = str;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28259a;
        String sessionId = this.f28261c;
        t0 this$0 = this.f28260b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(sessionId, "$id");
                this$0.f28270d.c(sessionId);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
                this$0.f28267a.c0(sessionId);
                return;
        }
    }
}
