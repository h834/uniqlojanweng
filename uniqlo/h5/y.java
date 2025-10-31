package h5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WorkContinuationImpl.java */
/* loaded from: classes.dex */
public final class y extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: s, reason: collision with root package name */
    public static final String f15561s = g5.l.f("WorkContinuationImpl");

    /* renamed from: b, reason: collision with root package name */
    public final l0 f15562b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15563c;

    /* renamed from: d, reason: collision with root package name */
    public final g5.e f15564d;

    /* renamed from: e, reason: collision with root package name */
    public final List<? extends g5.t> f15565e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f15566f;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f15567i;

    /* renamed from: p, reason: collision with root package name */
    public final List<y> f15568p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f15569q;

    /* renamed from: r, reason: collision with root package name */
    public o f15570r;

    public y() {
        throw null;
    }

    public y(@NonNull l0 l0Var, String str, @NonNull g5.e eVar, @NonNull List list) {
        this.f15562b = l0Var;
        this.f15563c = str;
        this.f15564d = eVar;
        this.f15565e = list;
        this.f15568p = null;
        this.f15566f = new ArrayList(list.size());
        this.f15567i = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (eVar == g5.e.REPLACE && ((g5.t) list.get(i10)).f14621b.u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String uuid = ((g5.t) list.get(i10)).f14620a.toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "id.toString()");
            this.f15566f.add(uuid);
            this.f15567i.add(uuid);
        }
    }

    public static boolean f0(@NonNull y yVar, @NonNull HashSet hashSet) {
        hashSet.addAll(yVar.f15566f);
        HashSet g0 = g0(yVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (g0.contains((String) it.next())) {
                return true;
            }
        }
        List<y> list = yVar.f15568p;
        if (list != null && !list.isEmpty()) {
            Iterator<y> it2 = list.iterator();
            while (it2.hasNext()) {
                if (f0(it2.next(), hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(yVar.f15566f);
        return false;
    }

    @NonNull
    public static HashSet g0(@NonNull y yVar) {
        HashSet hashSet = new HashSet();
        List<y> list = yVar.f15568p;
        if (list != null && !list.isEmpty()) {
            Iterator<y> it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().f15566f);
            }
        }
        return hashSet;
    }

    @NonNull
    public final g5.p e0() {
        if (!this.f15569q) {
            q5.e eVar = new q5.e(this);
            this.f15562b.f15495d.d(eVar);
            this.f15570r = eVar.f28117b;
        } else {
            g5.l.d().g(f15561s, "Already enqueued work ids (" + TextUtils.join(", ", this.f15566f) + ")");
        }
        return this.f15570r;
    }
}
