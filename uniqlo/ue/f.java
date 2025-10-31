package ue;

import af.f0;
import af.t;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.q;
import zr.z;

/* compiled from: ProcessDetailsProvider.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f32503a = new f();

    public static t a(f fVar, String processName, int i10, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        fVar.getClass();
        Intrinsics.checkNotNullParameter(processName, "processName");
        t.a aVar = new t.a();
        if (processName != null) {
            aVar.f795a = processName;
            aVar.f796b = i10;
            byte b9 = (byte) (aVar.f799e | 1);
            aVar.f797c = i11;
            aVar.f798d = false;
            aVar.f799e = (byte) (((byte) (b9 | 2)) | 4);
            t a10 = aVar.a();
            Intrinsics.checkNotNullExpressionValue(a10, "builder()\n      .setProc…ltProcess)\n      .build()");
            return a10;
        }
        throw new NullPointerException("Null processName");
    }

    @NotNull
    public static ArrayList b(@NotNull Context context) {
        ActivityManager activityManager;
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> list = null;
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        } else {
            activityManager = null;
        }
        if (activityManager != null) {
            list = activityManager.getRunningAppProcesses();
        }
        if (list == null) {
            list = b0.f39229a;
        }
        ArrayList r10 = z.r(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = r10.iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ActivityManager.RunningAppProcessInfo) next).uid != i10) {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.i(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it2.next();
            t.a aVar = new t.a();
            String str2 = runningAppProcessInfo.processName;
            if (str2 != null) {
                aVar.f795a = str2;
                aVar.f796b = runningAppProcessInfo.pid;
                byte b9 = (byte) (aVar.f799e | 1);
                aVar.f797c = runningAppProcessInfo.importance;
                aVar.f799e = (byte) (b9 | 2);
                aVar.f798d = Intrinsics.a(str2, str);
                aVar.f799e = (byte) (aVar.f799e | 4);
                arrayList2.add(aVar.a());
            } else {
                throw new NullPointerException("Null processName");
            }
        }
        return arrayList2;
    }

    @NotNull
    public final f0.e.d.a.c c(@NotNull Context context) {
        Object obj;
        String processName;
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        int myPid = Process.myPid();
        Iterator it = b(context).iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((f0.e.d.a.c) obj).b() == myPid) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        f0.e.d.a.c cVar = (f0.e.d.a.c) obj;
        if (cVar == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                processName = Process.myProcessName();
                Intrinsics.checkNotNullExpressionValue(processName, "{\n      Process.myProcessName()\n    }");
            } else {
                processName = Application.getProcessName();
                if (processName == null) {
                    processName = "";
                }
            }
            return a(this, processName, myPid, 0, 12);
        }
        return cVar;
    }
}
