package db;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static n f11925b;

    /* renamed from: a, reason: collision with root package name */
    public final b f11926a;

    public n(Context context) {
        b a10 = b.a(context);
        this.f11926a = a10;
        a10.b();
        a10.c();
    }

    public static synchronized n a(@NonNull Context context) {
        n nVar;
        synchronized (n.class) {
            Context applicationContext = context.getApplicationContext();
            synchronized (n.class) {
                nVar = f11925b;
                if (nVar == null) {
                    nVar = new n(applicationContext);
                    f11925b = nVar;
                }
            }
            return nVar;
        }
        return nVar;
    }

    public final synchronized void b() {
        b bVar = this.f11926a;
        ReentrantLock reentrantLock = bVar.f11914a;
        reentrantLock.lock();
        try {
            bVar.f11915b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }
}
