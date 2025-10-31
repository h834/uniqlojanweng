package lj;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntentExt.kt */
/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Map<Integer, String> f22509a = zr.l0.f(new Pair(4194304, "BROUGHT_TO_FRONT"), new Pair(32768, "CLEAR_TASK"), new Pair(67108864, "CLEAR_TOP"), new Pair(8388608, "EXCLUDE_FROM_RECENTS"), new Pair(33554432, "FORWARD_RESULT"), new Pair(1048576, "LAUNCHED_FROM_HISTORY"), new Pair(134217728, "MULTIPLE_TASK"), new Pair(524288, "NEW_DOCUMENT"), new Pair(268435456, "NEW_TASK"), new Pair(65536, "NO_ANIMATION"), new Pair(1073741824, "NO_HISTORY"), new Pair(262144, "NO_USER_ACTION"), new Pair(16777216, "PREVIOUS_IS_TOP"), new Pair(131072, "REORDER_TO_FRONT"), new Pair(2097152, "RESET_TASK_IF_NEEDED"), new Pair(8192, "RETAIN_IN_RECENTS"), new Pair(536870912, "SINGLE_TOP"), new Pair(16384, "TASK_ON_HOME"));

    @NotNull
    public static final String a(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(intent.toString());
        sb2.append("\n[flags] (0x");
        int flags = intent.getFlags();
        sb2.append(Integer.toHexString(flags));
        sb2.append(")\n");
        for (Map.Entry<Integer, String> entry : f22509a.entrySet()) {
            int intValue = entry.getKey().intValue();
            String value = entry.getValue();
            if ((flags & intValue) != 0) {
                sb2.append("  ");
                sb2.append(value);
                sb2.append("(0x");
                sb2.append(Integer.toHexString(intValue));
                sb2.append(")");
            }
        }
        sb2.append('\n');
        Bundle extras = intent.getExtras();
        if (extras != null) {
            sb2.append("[extras]\n");
            for (String str : extras.keySet()) {
                a2.p.q(sb2, "  ", str, ": ");
                sb2.append(extras.get(str));
                sb2.append('\n');
            }
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    public static boolean b(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter("sp_key", "key");
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("sp_key");
        if (pendingIntent != null) {
            return Intrinsics.a(pendingIntent.getCreatorPackage(), "com.uniqlo.sg.catalogue");
        }
        return false;
    }
}
