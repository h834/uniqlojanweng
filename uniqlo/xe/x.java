package xe;

import af.f0;
import af.s;
import af.u;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: CrashlyticsReportDataCapture.java */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f35653f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f35654g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f35655a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f35656b;

    /* renamed from: c, reason: collision with root package name */
    public final a f35657c;

    /* renamed from: d, reason: collision with root package name */
    public final gf.b f35658d;

    /* renamed from: e, reason: collision with root package name */
    public final ff.h f35659e;

    static {
        HashMap hashMap = new HashMap();
        f35653f = hashMap;
        a0.f.p(5, hashMap, "armeabi", 6, "armeabi-v7a", 9, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        f35654g = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.2.1");
    }

    public x(Context context, f0 f0Var, a aVar, gf.a aVar2, ff.f fVar) {
        this.f35655a = context;
        this.f35656b = f0Var;
        this.f35657c = aVar;
        this.f35658d = aVar2;
        this.f35659e = fVar;
    }

    public static af.p c(gf.c cVar, int i10) {
        af.p pVar;
        int i11 = 0;
        StackTraceElement[] stackTraceElementArr = cVar.f14769c;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        gf.c cVar2 = cVar.f14770d;
        if (i10 >= 8) {
            for (gf.c cVar3 = cVar2; cVar3 != null; cVar3 = cVar3.f14770d) {
                i11++;
            }
        }
        int i12 = i11;
        String str = cVar.f14768b;
        if (str != null) {
            String str2 = cVar.f14767a;
            List d5 = d(stackTraceElementArr, 4);
            if (d5 != null) {
                byte b9 = (byte) (0 | 1);
                if (cVar2 != null && i12 == 0) {
                    pVar = c(cVar2, i10 + 1);
                } else {
                    pVar = null;
                }
                if (b9 == 1) {
                    return new af.p(str, str2, d5, pVar, i12);
                }
                StringBuilder sb2 = new StringBuilder();
                if ((b9 & 1) == 0) {
                    sb2.append(" overflowCount");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
            }
            throw new NullPointerException("Null frames");
        }
        throw new NullPointerException("Null type");
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i10) {
        long j10;
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            s.a aVar = new s.a();
            aVar.f789e = i10;
            aVar.f790f = (byte) (aVar.f790f | 4);
            long j11 = 0;
            if (stackTraceElement.isNativeMethod()) {
                j10 = Math.max(stackTraceElement.getLineNumber(), 0L);
            } else {
                j10 = 0;
            }
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j11 = stackTraceElement.getLineNumber();
            }
            aVar.f785a = j10;
            byte b9 = (byte) (aVar.f790f | 1);
            aVar.f790f = b9;
            if (str != null) {
                aVar.f786b = str;
                aVar.f787c = fileName;
                aVar.f788d = j11;
                aVar.f790f = (byte) (b9 | 2);
                arrayList.add(aVar.a());
            } else {
                throw new NullPointerException("Null symbol");
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final List<f0.e.d.a.b.AbstractC0006a> a() {
        byte b9 = (byte) (((byte) (0 | 1)) | 2);
        a aVar = this.f35657c;
        String str = aVar.f35538e;
        if (str != null) {
            String str2 = aVar.f35535b;
            if (b9 == 3) {
                return Collections.singletonList(new af.o(0L, 0L, str, str2));
            }
            StringBuilder sb2 = new StringBuilder();
            if ((b9 & 1) == 0) {
                sb2.append(" baseAddress");
            }
            if ((b9 & 2) == 0) {
                sb2.append(" size");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
        throw new NullPointerException("Null name");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final af.u b(int i10) {
        boolean z10;
        Float f10;
        int i11;
        long j10;
        Intent registerReceiver;
        Context context = this.f35655a;
        Double d5 = null;
        boolean z11 = false;
        try {
            registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (IllegalStateException e10) {
            e = e10;
            z10 = false;
        }
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("status", -1);
            if (intExtra == -1 || (intExtra != 2 && intExtra != 5)) {
                z10 = false;
            } else {
                z10 = true;
            }
            try {
                int intExtra2 = registerReceiver.getIntExtra("level", -1);
                int intExtra3 = registerReceiver.getIntExtra("scale", -1);
                if (intExtra2 != -1 && intExtra3 != -1) {
                    f10 = Float.valueOf(intExtra2 / intExtra3);
                }
            } catch (IllegalStateException e11) {
                e = e11;
                Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                f10 = null;
                if (f10 != null) {
                }
                if (!z10) {
                }
                i11 = 1;
                if (!g.g()) {
                    z11 = true;
                }
                long a10 = g.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j10 = a10 - memoryInfo.availMem;
                if (j10 <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                u.a aVar = new u.a();
                aVar.f806a = d5;
                aVar.f807b = i11;
                byte b9 = (byte) (aVar.f812g | 1);
                aVar.f808c = z11;
                aVar.f809d = i10;
                aVar.f810e = j10;
                aVar.f811f = (r7.getBlockCount() * blockSize) - (blockSize * r7.getAvailableBlocks());
                aVar.f812g = (byte) (((byte) (((byte) (((byte) (b9 | 2)) | 4)) | 8)) | 16);
                return aVar.a();
            }
            f10 = null;
        } else {
            f10 = null;
            z10 = false;
        }
        if (f10 != null) {
            d5 = Double.valueOf(f10.doubleValue());
        }
        if (!z10 && f10 != null) {
            if (f10.floatValue() < 0.99d) {
                i11 = 2;
            } else {
                i11 = 3;
            }
        } else {
            i11 = 1;
        }
        if (!g.g() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z11 = true;
        }
        long a102 = g.a(context);
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
        j10 = a102 - memoryInfo2.availMem;
        if (j10 <= 0) {
            j10 = 0;
        }
        long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        u.a aVar2 = new u.a();
        aVar2.f806a = d5;
        aVar2.f807b = i11;
        byte b92 = (byte) (aVar2.f812g | 1);
        aVar2.f808c = z11;
        aVar2.f809d = i10;
        aVar2.f810e = j10;
        aVar2.f811f = (r7.getBlockCount() * blockSize2) - (blockSize2 * r7.getAvailableBlocks());
        aVar2.f812g = (byte) (((byte) (((byte) (((byte) (b92 | 2)) | 4)) | 8)) | 16);
        return aVar2.a();
    }
}
