package q5;

import androidx.work.impl.WorkDatabase;

/* compiled from: IdGenerator.kt */
/* loaded from: classes.dex */
public final class j {
    public static final int a(WorkDatabase workDatabase, String str) {
        int i10;
        Long a10 = workDatabase.q().a(str);
        int i11 = 0;
        if (a10 != null) {
            i10 = (int) a10.longValue();
        } else {
            i10 = 0;
        }
        if (i10 != Integer.MAX_VALUE) {
            i11 = i10 + 1;
        }
        workDatabase.q().b(new p5.d(Long.valueOf(i11), str));
        return i10;
    }
}
