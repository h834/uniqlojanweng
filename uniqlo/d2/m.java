package d2;

import android.telephony.TelephonyManager;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m {
    public static /* bridge */ /* synthetic */ void g(TelephonyManager telephonyManager, Executor executor, n nVar) {
        telephonyManager.registerTelephonyCallback(executor, nVar);
    }
}
