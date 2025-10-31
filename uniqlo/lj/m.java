package lj;

import android.app.ActivityManager;
import android.content.ComponentName;
import kotlin.jvm.functions.Function1;

/* compiled from: FragmentExt.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<ActivityManager.RunningTaskInfo, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final m f22525a = new m();

    public m() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName;
        String str;
        ComponentName componentName2;
        int i10;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
        componentName = runningTaskInfo2.baseActivity;
        String str2 = null;
        if (componentName != null) {
            str = componentName.getClassName();
        } else {
            str = null;
        }
        componentName2 = runningTaskInfo2.topActivity;
        if (componentName2 != null) {
            str2 = componentName2.getClassName();
        }
        i10 = runningTaskInfo2.numActivities;
        return a0.f.k(a2.p.n("{baseActivity: ", str, ", topActivity: ", str2, ", numActivities: "), i10, "}");
    }
}
