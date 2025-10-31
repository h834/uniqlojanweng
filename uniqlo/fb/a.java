package fb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public boolean f13665a = false;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue f13666b = new LinkedBlockingQueue();

    @NonNull
    @ResultIgnorabilityUnspecified
    public final IBinder a(@NonNull TimeUnit timeUnit) {
        com.google.android.gms.common.internal.r.i("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (!this.f13665a) {
            this.f13665a = true;
            IBinder iBinder = (IBinder) this.f13666b.poll(10000L, timeUnit);
            if (iBinder != null) {
                return iBinder;
            }
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        throw new IllegalStateException("Cannot call get on this connection more than once");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.f13666b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
    }
}
