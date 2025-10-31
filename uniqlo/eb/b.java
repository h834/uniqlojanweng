package eb;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.cloudmessaging.zza;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final class b {
    public static int h;

    /* renamed from: i, reason: collision with root package name */
    public static PendingIntent f12709i;

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f12710j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    public final Context f12712b;

    /* renamed from: c, reason: collision with root package name */
    public final y f12713c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f12714d;

    /* renamed from: f, reason: collision with root package name */
    public Messenger f12716f;

    /* renamed from: g, reason: collision with root package name */
    public i f12717g;

    /* renamed from: a, reason: collision with root package name */
    public final w.h f12711a = new w.h();

    /* renamed from: e, reason: collision with root package name */
    public final Messenger f12715e = new Messenger(new f(this, Looper.getMainLooper()));

    public b(@NonNull Context context) {
        this.f12712b = context;
        this.f12713c = new y(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f12714d = scheduledThreadPoolExecutor;
    }

    public final Task a(Bundle bundle) {
        final String num;
        int i10;
        synchronized (b.class) {
            int i11 = h;
            h = i11 + 1;
            num = Integer.toString(i11);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.f12711a) {
            this.f12711a.put(num, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f12713c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f12712b;
        synchronized (b.class) {
            i10 = 0;
            if (f12709i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f12709i = PendingIntent.getBroadcast(context, 0, intent2, zza.zza);
            }
            intent.putExtra("app", f12709i);
        }
        intent.putExtra("kid", "|ID|" + num + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f12715e);
        if (this.f12716f != null || this.f12717g != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.f12716f;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    Messenger messenger2 = this.f12717g.f12724a;
                    messenger2.getClass();
                    messenger2.send(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            final ScheduledFuture<?> schedule = this.f12714d.schedule(new d(taskCompletionSource, i10), 30L, TimeUnit.SECONDS);
            taskCompletionSource.getTask().addOnCompleteListener(z.f12766a, new OnCompleteListener() { // from class: eb.e
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    b bVar = b.this;
                    String str = num;
                    ScheduledFuture scheduledFuture = schedule;
                    synchronized (bVar.f12711a) {
                        bVar.f12711a.remove(str);
                    }
                    scheduledFuture.cancel(false);
                }
            });
            return taskCompletionSource.getTask();
        }
        if (this.f12713c.b() == 2) {
            this.f12712b.sendBroadcast(intent);
        } else {
            this.f12712b.startService(intent);
        }
        final ScheduledFuture schedule2 = this.f12714d.schedule(new d(taskCompletionSource, i10), 30L, TimeUnit.SECONDS);
        taskCompletionSource.getTask().addOnCompleteListener(z.f12766a, new OnCompleteListener() { // from class: eb.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                b bVar = b.this;
                String str = num;
                ScheduledFuture scheduledFuture = schedule2;
                synchronized (bVar.f12711a) {
                    bVar.f12711a.remove(str);
                }
                scheduledFuture.cancel(false);
            }
        });
        return taskCompletionSource.getTask();
    }

    public final void b(Bundle bundle, String str) {
        synchronized (this.f12711a) {
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f12711a.remove(str);
            if (taskCompletionSource == null) {
                Log.w("Rpc", "Missing callback for " + str);
                return;
            }
            taskCompletionSource.setResult(bundle);
        }
    }
}
