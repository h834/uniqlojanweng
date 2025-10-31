package e1;

import android.content.Context;
import android.view.LayoutInflater;

/* compiled from: ResourceCursorAdapter.java */
/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: p, reason: collision with root package name */
    public final int f12396p;

    /* renamed from: q, reason: collision with root package name */
    public final int f12397q;

    /* renamed from: r, reason: collision with root package name */
    public final LayoutInflater f12398r;

    @Deprecated
    public c(Context context, int i10) {
        super(context);
        this.f12397q = i10;
        this.f12396p = i10;
        this.f12398r = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
