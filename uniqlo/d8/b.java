package d8;

import kotlin.jvm.internal.Intrinsics;
import q8.t0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11792b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11793c;

    public /* synthetic */ b(Object obj, int i10, long j10) {
        this.f11791a = i10;
        this.f11793c = obj;
        this.f11792b = j10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f11791a;
        long j10 = this.f11792b;
        Object obj = this.f11793c;
        switch (i10) {
            case 0:
                d this$0 = (d) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f11795a.d(j10);
                return;
            default:
                t0 this$02 = (t0) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f28267a.Z(j10);
                return;
        }
    }
}
