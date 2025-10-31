package qa;

import android.view.View;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;

/* compiled from: FlexLine.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public int f28311e;

    /* renamed from: f, reason: collision with root package name */
    public int f28312f;

    /* renamed from: g, reason: collision with root package name */
    public int f28313g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f28314i;

    /* renamed from: j, reason: collision with root package name */
    public float f28315j;

    /* renamed from: k, reason: collision with root package name */
    public float f28316k;

    /* renamed from: l, reason: collision with root package name */
    public int f28317l;

    /* renamed from: m, reason: collision with root package name */
    public int f28318m;

    /* renamed from: o, reason: collision with root package name */
    public int f28320o;

    /* renamed from: p, reason: collision with root package name */
    public int f28321p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f28322q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f28323r;

    /* renamed from: a, reason: collision with root package name */
    public int f28307a = a.e.API_PRIORITY_OTHER;

    /* renamed from: b, reason: collision with root package name */
    public int f28308b = a.e.API_PRIORITY_OTHER;

    /* renamed from: c, reason: collision with root package name */
    public int f28309c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f28310d = Integer.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f28319n = new ArrayList();

    public final void a(View view, int i10, int i11, int i12, int i13) {
        b bVar = (b) view.getLayoutParams();
        this.f28307a = Math.min(this.f28307a, (view.getLeft() - bVar.z()) - i10);
        this.f28308b = Math.min(this.f28308b, (view.getTop() - bVar.E()) - i11);
        this.f28309c = Math.max(this.f28309c, bVar.P() + view.getRight() + i12);
        this.f28310d = Math.max(this.f28310d, bVar.y() + view.getBottom() + i13);
    }
}
