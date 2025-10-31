package a1;

import ag.z;
import android.content.Intent;
import android.database.Cursor;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import androidx.media3.common.p;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.j0;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.remoteconfig.internal.b;
import d2.j;
import ea.s;
import fg.a;
import g2.e;
import h2.d0;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import je.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import la.p;
import ma.a;
import mq.c;
import qh.c;
import re.q;
import re.r;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements OnSuccessListener, OnCompleteListener, y0.c, OnFailureListener, j.a, d2.e, MediaCodecUtil.e, e.a, a.InterfaceC0310a, p.a, a.InterfaceC0183a, fq.d, SuccessContinuation, re.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f124a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f125b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f124a = i10;
        this.f125b = obj;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.e
    public int a(Object obj) {
        boolean z10;
        androidx.media3.common.i iVar = (androidx.media3.common.i) this.f125b;
        androidx.media3.exoplayer.mediacodec.d dVar = (androidx.media3.exoplayer.mediacodec.d) obj;
        Pattern pattern = MediaCodecUtil.f4842a;
        dVar.getClass();
        String str = iVar.f3973t;
        String str2 = dVar.f4864b;
        if (!str2.equals(str) && !str2.equals(MediaCodecUtil.b(iVar))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || !dVar.c(iVar, false)) {
            return 0;
        }
        return 1;
    }

    @Override // d2.e
    public void accept(Object obj) {
        ((b.a) obj).e((Exception) this.f125b);
    }

    @Override // la.p.a, fq.c, ba.g
    public Object apply(Object obj) {
        Map map = (Map) this.f125b;
        Cursor cursor = (Cursor) obj;
        ba.c cVar = p.f22380f;
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j10));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j10), set);
            }
            set.add(new p.b(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    @Override // ma.a.InterfaceC0310a
    public Object execute() {
        ka.j jVar = (ka.j) this.f125b;
        Iterator<s> it = jVar.f20784b.D().iterator();
        while (it.hasNext()) {
            jVar.f20785c.b(it.next(), 1);
        }
        return null;
    }

    @Override // fg.a.InterfaceC0183a
    public void f(fg.b bVar) {
        switch (this.f124a) {
            case 11:
                te.a aVar = (te.a) this.f125b;
                aVar.getClass();
                nd.d dVar = nd.d.f24381w;
                dVar.c("AnalyticsConnector now available.");
                je.a aVar2 = (je.a) bVar.get();
                ve.e eVar = new ve.e(aVar2);
                te.b bVar2 = new te.b();
                a.InterfaceC0258a e10 = aVar2.e("clx", bVar2);
                if (e10 == null) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
                    }
                    a.InterfaceC0258a e11 = aVar2.e("crash", bVar2);
                    if (e11 != null) {
                        Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
                    }
                    e10 = e11;
                }
                if (e10 != null) {
                    dVar.c("Registered Firebase Analytics listener.");
                    ve.d dVar2 = new ve.d();
                    ve.c cVar = new ve.c(eVar, TimeUnit.MILLISECONDS);
                    synchronized (aVar) {
                        Iterator it = aVar.f31684d.iterator();
                        while (it.hasNext()) {
                            dVar2.b((we.a) it.next());
                        }
                        bVar2.f31686b = dVar2;
                        bVar2.f31685a = cVar;
                        aVar.f31683c = dVar2;
                        aVar.f31682b = cVar;
                    }
                    return;
                }
                dVar.o("Could not register Firebase Analytics listener; a listener is already registered.", null);
                return;
            default:
                ((dh.a) bVar.get()).a((ue.c) this.f125b);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Registering RemoteConfig Rollouts subscriber", null);
                    return;
                }
                return;
        }
    }

    @Override // re.d
    public Object g(r rVar) {
        int i10 = this.f124a;
        Object obj = this.f125b;
        switch (i10) {
            case 0:
                return obj;
            default:
                return FirebasePerfRegistrar.b((q) obj, rVar);
        }
    }

    @Override // d2.j.a
    public void invoke(Object obj) {
        switch (this.f124a) {
            case 3:
                ((p.c) obj).P(d0.this.O);
                return;
            default:
                ((i2.b) obj).getClass();
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i10 = this.f124a;
        Object obj = this.f125b;
        switch (i10) {
            case 0:
                j0.a((Intent) obj);
                return;
            default:
                tr.c result = (tr.c) obj;
                Intrinsics.checkNotNullParameter(result, "$result");
                Intrinsics.checkNotNullParameter(task, "task");
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    if (exception != null) {
                        result.onError(exception);
                        return;
                    }
                    return;
                }
                String str = (String) task.getResult();
                if (str != null) {
                    result.onSuccess(str);
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception e10) {
        String str;
        HiddenActivity this$0 = (HiddenActivity) this.f125b;
        int i10 = HiddenActivity.f3059c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e10, "e");
        if ((e10 instanceof ApiException) && b1.a.f6384a.contains(Integer.valueOf(((ApiException) e10).getStatusCode()))) {
            str = "GET_INTERRUPTED";
        } else {
            str = "GET_NO_CREDENTIALS";
        }
        ResultReceiver resultReceiver = this$0.f3060a;
        Intrinsics.c(resultReceiver);
        this$0.a(resultReceiver, str, "During begin sign in, failure response from one tap: " + e10.getMessage());
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        dq.b andSet;
        int i10 = this.f124a;
        Object obj2 = this.f125b;
        switch (i10) {
            case 0:
                Function1 tmp0 = (Function1) obj2;
                int i11 = HiddenActivity.f3059c;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
                return;
            default:
                c.a aVar = (c.a) ((bq.j) obj2);
                dq.b bVar = aVar.get();
                gq.b bVar2 = gq.b.DISPOSED;
                if (bVar != bVar2 && (andSet = aVar.getAndSet(bVar2)) != bVar2) {
                    bq.k<? super T> kVar = aVar.f23616a;
                    try {
                        if (obj == null) {
                            kVar.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                        } else {
                            kVar.onSuccess(obj);
                        }
                        if (andSet != null) {
                            andSet.dispose();
                        }
                    } catch (Throwable th2) {
                        if (andSet != null) {
                            andSet.dispose();
                        }
                        throw th2;
                    }
                }
                aVar.a();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // fq.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean test(Object obj) {
        long J;
        long G;
        boolean z10;
        int i10 = this.f124a;
        Object obj2 = this.f125b;
        switch (i10) {
            case 13:
                ag.e eVar = (ag.e) obj2;
                eVar.getClass();
                long I = ((rh.e) obj).I();
                long a10 = eVar.f868c.a();
                File file = new File(eVar.f867b.getApplicationContext().getFilesDir(), "fiam_eligible_campaigns_cache_file");
                if (I != 0) {
                    if (a10 >= I) {
                        return false;
                    }
                } else if (file.exists()) {
                    if (a10 >= TimeUnit.DAYS.toMillis(1L) + file.lastModified()) {
                        return false;
                    }
                }
                return true;
            default:
                z zVar = (z) obj2;
                qh.c cVar = (qh.c) obj;
                if (!zVar.f983k.f965b) {
                    if (cVar.K().equals(c.EnumC0386c.VANILLA_PAYLOAD)) {
                        J = cVar.N().J();
                        G = cVar.N().G();
                    } else {
                        if (cVar.K().equals(c.EnumC0386c.EXPERIMENTAL_PAYLOAD)) {
                            J = cVar.I().J();
                            G = cVar.I().G();
                        }
                        z10 = false;
                        if (!z10) {
                            return false;
                        }
                    }
                    long a11 = zVar.f977d.a();
                    if (a11 > J && a11 < G) {
                        z10 = true;
                        if (!z10) {
                        }
                    }
                    z10 = false;
                    if (!z10) {
                    }
                }
                return true;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        b.a aVar = (b.a) this.f125b;
        int[] iArr = com.google.firebase.remoteconfig.internal.b.f10143j;
        return Tasks.forResult(aVar);
    }
}
