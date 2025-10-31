package he;

import android.content.Context;
import fg.b;
import java.util.HashMap;

/* compiled from: AbtComponent.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f15784a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final b<je.a> f15785b;

    public a(Context context, b<je.a> bVar) {
        this.f15785b = bVar;
    }

    public final synchronized ge.b a(String str) {
        if (!this.f15784a.containsKey(str)) {
            this.f15784a.put(str, new ge.b(this.f15785b, str));
        }
        return (ge.b) this.f15784a.get(str);
    }
}
