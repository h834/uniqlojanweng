package o;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.m;

/* compiled from: ArchTaskExecutor.java */
/* loaded from: classes.dex */
public final class c extends m {

    /* renamed from: b, reason: collision with root package name */
    public static volatile c f25523b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public static final b f25524c = new b(0);

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final d f25525a = new d();

    @NonNull
    public static c a() {
        if (f25523b != null) {
            return f25523b;
        }
        synchronized (c.class) {
            if (f25523b == null) {
                f25523b = new c();
            }
        }
        return f25523b;
    }

    public final void b(@NonNull Runnable runnable) {
        d dVar = this.f25525a;
        if (dVar.f25528c == null) {
            synchronized (dVar.f25526a) {
                if (dVar.f25528c == null) {
                    dVar.f25528c = Handler.createAsync(Looper.getMainLooper());
                }
            }
        }
        dVar.f25528c.post(runnable);
    }
}
