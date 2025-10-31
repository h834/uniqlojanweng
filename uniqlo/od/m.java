package od;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public final n f25785a;

    /* renamed from: b, reason: collision with root package name */
    public final IntentFilter f25786b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f25787c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f25788d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public l f25789e = null;

    public m(n nVar, IntentFilter intentFilter, Context context) {
        this.f25785a = nVar;
        this.f25786b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.f25787c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        l lVar;
        HashSet hashSet = this.f25788d;
        boolean isEmpty = hashSet.isEmpty();
        Context context = this.f25787c;
        if (!isEmpty && this.f25789e == null) {
            l lVar2 = new l(this);
            this.f25789e = lVar2;
            int i10 = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.f25786b;
            if (i10 >= 33) {
                context.registerReceiver(lVar2, intentFilter, 2);
            } else {
                context.registerReceiver(lVar2, intentFilter);
            }
        }
        if (hashSet.isEmpty() && (lVar = this.f25789e) != null) {
            context.unregisterReceiver(lVar);
            this.f25789e = null;
        }
    }
}
