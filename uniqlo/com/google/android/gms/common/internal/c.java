package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class c<T extends IInterface> {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;

    @NonNull
    public static final String DEFAULT_ACCOUNT = "<<default account>>";

    @NonNull
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private volatile String zzA;
    private fb.b zzB;
    private boolean zzC;
    private volatile c1 zzD;
    l1 zza;
    final Handler zzb;

    @NonNull
    protected InterfaceC0107c zzc;

    @NonNull
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final i zzn;
    private final fb.f zzo;
    private final Object zzp;
    private final Object zzq;
    private m zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private z0 zzu;
    private int zzv;
    private final a zzw;
    private final b zzx;
    private final int zzy;
    private final String zzz;
    private static final fb.d[] zze = new fb.d[0];

    @NonNull
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public interface a {
        void a(Bundle bundle);

        void b(int i10);
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public interface b {
        void c(@NonNull fb.b bVar);
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* renamed from: com.google.android.gms.common.internal.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0107c {
        void a(@NonNull fb.b bVar);
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public class d implements InterfaceC0107c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.c.InterfaceC0107c
        public final void a(@NonNull fb.b bVar) {
            boolean z10;
            if (bVar.f13669b == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            c cVar = c.this;
            if (z10) {
                cVar.getRemoteService(null, cVar.getScopes());
            } else if (cVar.zzx != null) {
                cVar.zzx.c(bVar);
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public interface e {
    }

    public c(@NonNull Context context, @NonNull Handler handler, @NonNull i iVar, @NonNull fb.f fVar, int i10, a aVar, b bVar) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        if (context != null) {
            this.zzl = context;
            if (handler != null) {
                this.zzb = handler;
                this.zzm = handler.getLooper();
                if (iVar != null) {
                    this.zzn = iVar;
                    if (fVar != null) {
                        this.zzo = fVar;
                        this.zzy = i10;
                        this.zzw = aVar;
                        this.zzx = bVar;
                        this.zzz = null;
                        return;
                    }
                    throw new NullPointerException("API availability must not be null");
                }
                throw new NullPointerException("Supervisor must not be null");
            }
            throw new NullPointerException("Handler must not be null");
        }
        throw new NullPointerException("Context must not be null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
    
        if (r0.f8788a >= r2.f8788a) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void zzj(c cVar, c1 c1Var) {
        t tVar;
        cVar.zzD = c1Var;
        if (cVar.usesClientTelemetry()) {
            f fVar = c1Var.f8686d;
            s a10 = s.a();
            if (fVar == null) {
                tVar = null;
            } else {
                tVar = fVar.f8701a;
            }
            synchronized (a10) {
                if (tVar == null) {
                    tVar = s.f8785c;
                } else {
                    t tVar2 = a10.f8786a;
                    if (tVar2 != null) {
                    }
                }
                a10.f8786a = tVar;
            }
        }
    }

    public static /* bridge */ /* synthetic */ void zzk(c cVar, int i10) {
        int i11;
        int i12;
        synchronized (cVar.zzp) {
            i11 = cVar.zzv;
        }
        if (i11 == 3) {
            cVar.zzC = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = cVar.zzb;
        handler.sendMessage(handler.obtainMessage(i12, cVar.zzd.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean zzn(c cVar, int i10, int i11, IInterface iInterface) {
        synchronized (cVar.zzp) {
            if (cVar.zzv != i10) {
                return false;
            }
            cVar.zzp(i11, iInterface);
            return true;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot read field "wordsInUse" because "set" is null
        	at java.base/java.util.BitSet.or(BitSet.java:945)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:759)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:838)
        	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:711)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public static /* bridge */ /* synthetic */ boolean zzo(com.google.android.gms.common.internal.c r2) {
        /*
            boolean r0 = r2.zzC
            r1 = 0
            if (r0 == 0) goto L6
            goto L24
        L6:
            java.lang.String r0 = r2.getServiceDescriptor()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L11
            goto L24
        L11:
            java.lang.String r0 = r2.getLocalStartServiceAction()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1c
            goto L24
        L1c:
            java.lang.String r2 = r2.getServiceDescriptor()     // Catch: java.lang.ClassNotFoundException -> L24
            java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L24
            r1 = 1
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.c.zzo(com.google.android.gms.common.internal.c):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void zzp(int i10, IInterface iInterface) {
        boolean z10;
        boolean z11;
        boolean z12;
        l1 l1Var;
        l1 l1Var2;
        if (i10 != 4) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (iInterface == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z10 == z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        r.b(z12);
        synchronized (this.zzp) {
            try {
                this.zzv = i10;
                this.zzs = iInterface;
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3) {
                        if (i10 == 4) {
                            r.j(iInterface);
                            onConnectedLocked(iInterface);
                        }
                    } else {
                        z0 z0Var = this.zzu;
                        if (z0Var != null && (l1Var2 = this.zza) != null) {
                            Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + l1Var2.f8762a + " on " + l1Var2.f8763b);
                            i iVar = this.zzn;
                            String str = this.zza.f8762a;
                            r.j(str);
                            String str2 = this.zza.f8763b;
                            zze();
                            iVar.b(str, str2, z0Var, this.zza.f8764c);
                            this.zzd.incrementAndGet();
                        }
                        z0 z0Var2 = new z0(this, this.zzd.get());
                        this.zzu = z0Var2;
                        if (this.zzv == 3 && getLocalStartServiceAction() != null) {
                            l1Var = new l1(getContext().getPackageName(), getLocalStartServiceAction(), false);
                        } else {
                            l1Var = new l1(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup());
                        }
                        this.zza = l1Var;
                        if (l1Var.f8764c && getMinApkVersion() < 17895000) {
                            throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.f8762a)));
                        }
                        i iVar2 = this.zzn;
                        String str3 = this.zza.f8762a;
                        r.j(str3);
                        if (!iVar2.c(new g1(str3, this.zza.f8763b, this.zza.f8764c), z0Var2, zze(), getBindServiceExecutor())) {
                            l1 l1Var3 = this.zza;
                            Log.w("GmsClient", "unable to connect to service: " + l1Var3.f8762a + " on " + l1Var3.f8763b);
                            zzl(16, null, this.zzd.get());
                        }
                    }
                } else {
                    z0 z0Var3 = this.zzu;
                    if (z0Var3 != null) {
                        i iVar3 = this.zzn;
                        String str4 = this.zza.f8762a;
                        r.j(str4);
                        String str5 = this.zza.f8763b;
                        zze();
                        iVar3.b(str4, str5, z0Var3, this.zza.f8764c);
                        this.zzu = null;
                    }
                }
            } finally {
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int c10 = this.zzo.c(this.zzl, getMinApkVersion());
        if (c10 != 0) {
            zzp(1, null);
            triggerNotAvailable(new d(), c10, null);
        } else {
            connect(new d());
        }
    }

    public final void checkConnected() {
        if (isConnected()) {
        } else {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(@NonNull InterfaceC0107c interfaceC0107c) {
        if (interfaceC0107c != null) {
            this.zzc = interfaceC0107c;
            zzp(2, null);
            return;
        }
        throw new NullPointerException("Connection progress callbacks cannot be null.");
    }

    public abstract T createServiceInterface(@NonNull IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        synchronized (this.zzt) {
            try {
                int size = this.zzt.size();
                for (int i10 = 0; i10 < size; i10++) {
                    x0 x0Var = (x0) this.zzt.get(i10);
                    synchronized (x0Var) {
                        x0Var.f8804a = null;
                    }
                }
                this.zzt.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        zzp(1, null);
    }

    public void dump(@NonNull String str, @NonNull FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @NonNull String[] strArr) {
        int i10;
        IInterface iInterface;
        m mVar;
        synchronized (this.zzp) {
            i10 = this.zzv;
            iInterface = this.zzs;
        }
        synchronized (this.zzq) {
            mVar = this.zzr;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            printWriter.print("UNKNOWN");
                        } else {
                            printWriter.print("DISCONNECTING");
                        }
                    } else {
                        printWriter.print("CONNECTED");
                    }
                } else {
                    printWriter.print("LOCAL_CONNECTING");
                }
            } else {
                printWriter.print("REMOTE_CONNECTING");
            }
        } else {
            printWriter.print("DISCONNECTED");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (mVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(mVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j10 = this.zzh;
            append.println(j10 + " " + simpleDateFormat.format(new Date(j10)));
        }
        if (this.zzg > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i11 = this.zzf;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        printWriter.append((CharSequence) String.valueOf(i11));
                    } else {
                        printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
                    }
                } else {
                    printWriter.append("CAUSE_NETWORK_LOST");
                }
            } else {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j11 = this.zzg;
            append2.println(j11 + " " + simpleDateFormat.format(new Date(j11)));
        }
        if (this.zzj > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) com.google.android.gms.common.api.b.a(this.zzi));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j12 = this.zzj;
            append3.println(j12 + " " + simpleDateFormat.format(new Date(j12)));
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    @NonNull
    public fb.d[] getApiFeatures() {
        return zze;
    }

    public final fb.d[] getAvailableFeatures() {
        c1 c1Var = this.zzD;
        if (c1Var == null) {
            return null;
        }
        return c1Var.f8684b;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    @NonNull
    public final Context getContext() {
        return this.zzl;
    }

    @NonNull
    public String getEndpointPackageName() {
        l1 l1Var;
        if (isConnected() && (l1Var = this.zza) != null) {
            return l1Var.f8763b;
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    @NonNull
    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    @NonNull
    public final Looper getLooper() {
        return this.zzm;
    }

    public int getMinApkVersion() {
        return fb.f.f13689a;
    }

    public void getRemoteService(k kVar, @NonNull Set<Scope> set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String str = this.zzA;
        int i10 = fb.f.f13689a;
        Scope[] scopeArr = g.f8708w;
        Bundle bundle = new Bundle();
        int i11 = this.zzy;
        fb.d[] dVarArr = g.f8709x;
        g gVar = new g(6, i11, i10, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        gVar.f8713d = this.zzl.getPackageName();
        gVar.f8716i = getServiceRequestExtraArgs;
        if (set != null) {
            gVar.f8715f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account(DEFAULT_ACCOUNT, "com.google");
            }
            gVar.f8717p = account;
            if (kVar != null) {
                gVar.f8714e = kVar.asBinder();
            }
        } else if (requiresAccount()) {
            gVar.f8717p = getAccount();
        }
        gVar.f8718q = zze;
        gVar.f8719r = getApiFeatures();
        if (usesClientTelemetry()) {
            gVar.u = true;
        }
        try {
            synchronized (this.zzq) {
                m mVar = this.zzr;
                if (mVar != null) {
                    mVar.j(new y0(this, this.zzd.get()), gVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            triggerConnectionSuspended(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    @NonNull
    public Set<Scope> getScopes() {
        return Collections.emptySet();
    }

    @NonNull
    public final T getService() {
        T t7;
        synchronized (this.zzp) {
            if (this.zzv != 5) {
                checkConnected();
                t7 = (T) this.zzs;
                r.k(t7, "Client is connected but service is null");
            } else {
                throw new DeadObjectException();
            }
        }
        return t7;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.zzq) {
            m mVar = this.zzr;
            if (mVar == null) {
                return null;
            }
            return mVar.asBinder();
        }
    }

    @NonNull
    public abstract String getServiceDescriptor();

    @NonNull
    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    @NonNull
    public abstract String getStartServiceAction();

    @NonNull
    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public f getTelemetryConfiguration() {
        c1 c1Var = this.zzD;
        if (c1Var == null) {
            return null;
        }
        return c1Var.f8686d;
    }

    public boolean getUseDynamicLookup() {
        if (getMinApkVersion() >= 211700000) {
            return true;
        }
        return false;
    }

    public boolean hasConnectionInfo() {
        if (this.zzD != null) {
            return true;
        }
        return false;
    }

    public boolean isConnected() {
        boolean z10;
        synchronized (this.zzp) {
            if (this.zzv == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public boolean isConnecting() {
        boolean z10;
        synchronized (this.zzp) {
            int i10 = this.zzv;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public void onConnectedLocked(@NonNull T t7) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(@NonNull fb.b bVar) {
        this.zzi = bVar.f13669b;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i10) {
        this.zzf = i10;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i10, IBinder iBinder, Bundle bundle, int i11) {
        this.zzb.sendMessage(this.zzb.obtainMessage(1, i11, -1, new a1(this, i10, iBinder, bundle)));
    }

    public void onUserSignOut(@NonNull e eVar) {
        com.google.android.gms.common.api.internal.f0 f0Var = (com.google.android.gms.common.api.internal.f0) eVar;
        f0Var.f8546a.f8565m.f8544v.post(new com.google.android.gms.common.api.internal.e0(f0Var));
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(@NonNull String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i10) {
        this.zzb.sendMessage(this.zzb.obtainMessage(6, this.zzd.get(), i10));
    }

    public void triggerNotAvailable(@NonNull InterfaceC0107c interfaceC0107c, int i10, PendingIntent pendingIntent) {
        if (interfaceC0107c != null) {
            this.zzc = interfaceC0107c;
            this.zzb.sendMessage(this.zzb.obtainMessage(3, this.zzd.get(), i10, pendingIntent));
            return;
        }
        throw new NullPointerException("Connection progress callbacks cannot be null.");
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    public final String zze() {
        String str = this.zzz;
        if (str == null) {
            return this.zzl.getClass().getName();
        }
        return str;
    }

    public final void zzl(int i10, Bundle bundle, int i11) {
        this.zzb.sendMessage(this.zzb.obtainMessage(7, i11, -1, new b1(this, i10)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(@NonNull Context context, @NonNull Looper looper, int i10, a aVar, b bVar, String str) {
        this(context, looper, r3, r4, i10, aVar, bVar, str);
        j1 a10 = i.a(context);
        fb.f fVar = fb.f.f13690b;
        r.j(aVar);
        r.j(bVar);
    }

    public void disconnect(@NonNull String str) {
        this.zzk = str;
        disconnect();
    }

    public c(@NonNull Context context, @NonNull Looper looper, @NonNull i iVar, @NonNull fb.f fVar, int i10, a aVar, b bVar, String str) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        if (context != null) {
            this.zzl = context;
            if (looper != null) {
                this.zzm = looper;
                if (iVar != null) {
                    this.zzn = iVar;
                    if (fVar != null) {
                        this.zzo = fVar;
                        this.zzb = new w0(this, looper);
                        this.zzy = i10;
                        this.zzw = aVar;
                        this.zzx = bVar;
                        this.zzz = str;
                        return;
                    }
                    throw new NullPointerException("API availability must not be null");
                }
                throw new NullPointerException("Supervisor must not be null");
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("Context must not be null");
    }
}
