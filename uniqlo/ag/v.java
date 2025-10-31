package ag;

import com.fastretailing.data.common.entity.SPAResponseT;
import d2.j;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v implements fq.b, j.a, yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f963a;

    public /* synthetic */ v(int i10) {
        this.f963a = i10;
    }

    @Override // fq.b
    public void accept(Object obj) {
        switch (this.f963a) {
            case 0:
                mp.t.z("Event Triggered: " + ((String) obj));
                return;
            case 1:
                mp.t.E(String.format(Locale.US, "Successfully fetched %d messages from backend", Integer.valueOf(((rh.e) obj).J().size())));
                return;
            default:
                mp.t.F("Impression store read fail: " + ((Throwable) obj).getMessage());
                return;
        }
    }

    @Override // yq.j
    public Object apply(Object obj) {
        switch (this.f963a) {
            case 0:
                Throwable it = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new SPAResponseT(null, null);
            default:
                Throwable it2 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.FALSE;
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        switch (this.f963a) {
            case 0:
                ((i2.b) obj).getClass();
                return;
            case 1:
                ((i2.b) obj).getClass();
                return;
            default:
                ((i2.b) obj).getClass();
                return;
        }
    }
}
