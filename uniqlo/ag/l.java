package ag;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements fq.b, yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f916a;

    public /* synthetic */ l(int i10) {
        this.f916a = i10;
    }

    @Override // fq.b
    public void accept(Object obj) {
        switch (this.f916a) {
            case 0:
                Log.e("FIAM.Headless", "Rate limiter client write failure");
                return;
            default:
                mp.t.F("Cache write error: " + ((Throwable) obj).getMessage());
                return;
        }
    }

    @Override // yq.j
    public Object apply(Object obj) {
        switch (this.f916a) {
            case 0:
                Throwable it = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return "";
            default:
                Throwable it2 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.FALSE;
        }
    }
}
