package eb;

import android.os.Bundle;
import com.google.android.gms.cloudmessaging.zzt;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final class u extends v {
    public u(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // eb.v
    public final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new zzt("Invalid response to one way request", null));
        }
    }

    @Override // eb.v
    public final boolean b() {
        return true;
    }
}
