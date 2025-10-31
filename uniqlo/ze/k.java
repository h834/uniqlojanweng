package ze;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: RolloutAssignmentList.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f38354a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final int f38355b = 128;

    public final synchronized List<j> a() {
        return Collections.unmodifiableList(new ArrayList(this.f38354a));
    }

    public final synchronized boolean b(List<j> list) {
        this.f38354a.clear();
        if (list.size() > this.f38355b) {
            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f38355b, null);
            return this.f38354a.addAll(list.subList(0, this.f38355b));
        }
        return this.f38354a.addAll(list);
    }
}
