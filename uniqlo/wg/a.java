package wg;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.util.k;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import yg.e;

/* compiled from: CpuGaugeCollector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final rg.a f34232g = rg.a.d();
    public static final long h = TimeUnit.SECONDS.toMicros(1);

    /* renamed from: e, reason: collision with root package name */
    public ScheduledFuture f34237e = null;

    /* renamed from: f, reason: collision with root package name */
    public long f34238f = -1;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue<e> f34233a = new ConcurrentLinkedQueue<>();

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f34234b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c, reason: collision with root package name */
    public final String f34235c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";

    /* renamed from: d, reason: collision with root package name */
    public final long f34236d = Os.sysconf(OsConstants._SC_CLK_TCK);

    public final synchronized void a(long j10, k kVar) {
        this.f34238f = j10;
        try {
            this.f34237e = this.f34234b.scheduleAtFixedRate(new s1.a(19, this, kVar), 0L, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            f34232g.f("Unable to start collecting Cpu Metrics: " + e10.getMessage());
        }
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00a2: MOVE (r2 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:163), block:B:40:0x00a2 */
    public final e b(k kVar) {
        rg.a aVar;
        rg.a aVar2;
        long j10 = this.f34236d;
        rg.a aVar3 = f34232g;
        if (kVar == null) {
            return null;
        }
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f34235c));
                try {
                    long a10 = kVar.a() + kVar.f10119a;
                    String[] split = bufferedReader.readLine().split(" ");
                    long parseLong = Long.parseLong(split[13]);
                    long parseLong2 = Long.parseLong(split[15]);
                    long parseLong3 = Long.parseLong(split[14]);
                    long parseLong4 = Long.parseLong(split[16]);
                    e.b J = e.J();
                    J.s();
                    e.G((e) J.f10483b, a10);
                    double d5 = (parseLong3 + parseLong4) / j10;
                    long j11 = h;
                    try {
                        long round = Math.round(d5 * j11);
                        J.s();
                        e.I((e) J.f10483b, round);
                        long round2 = Math.round(((parseLong + parseLong2) / j10) * j11);
                        J.s();
                        e.H((e) J.f10483b, round2);
                        e q10 = J.q();
                        bufferedReader.close();
                        return q10;
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        try {
                            bufferedReader.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (IOException e10) {
                e = e10;
                aVar2 = aVar3;
                aVar2.f("Unable to read 'proc/[pid]/stat' file: " + e.getMessage());
                return null;
            } catch (ArrayIndexOutOfBoundsException e11) {
                e = e11;
                aVar3.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
                return null;
            } catch (NullPointerException e12) {
                e = e12;
                aVar3.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
                return null;
            } catch (NumberFormatException e13) {
                e = e13;
                aVar3.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
                return null;
            }
        } catch (IOException e14) {
            e = e14;
            aVar2 = aVar;
            aVar2.f("Unable to read 'proc/[pid]/stat' file: " + e.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e15) {
            e = e15;
            aVar3.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e16) {
            e = e16;
            aVar3.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e17) {
            e = e17;
            aVar3.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }
}
