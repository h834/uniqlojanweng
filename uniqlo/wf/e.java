package wf;

import android.view.LayoutInflater;
import uf.n;
import vf.h;
import vf.i;
import xf.j;

/* compiled from: DaggerInAppMessageComponent.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public wr.a<n> f34215a;

    /* renamed from: b, reason: collision with root package name */
    public wr.a<LayoutInflater> f34216b;

    /* renamed from: c, reason: collision with root package name */
    public uf.g f34217c;

    /* renamed from: d, reason: collision with root package name */
    public wr.a<vf.f> f34218d;

    /* renamed from: e, reason: collision with root package name */
    public wr.a<h> f34219e;

    /* renamed from: f, reason: collision with root package name */
    public wr.a<vf.a> f34220f;

    /* renamed from: g, reason: collision with root package name */
    public wr.a<vf.d> f34221g;

    public e(j jVar) {
        this.f34215a = tf.a.a(new uf.b(jVar, 2));
        wr.a<LayoutInflater> a10 = tf.a.a(new xf.b(jVar, 1));
        this.f34216b = a10;
        uf.g gVar = new uf.g(jVar, 1);
        this.f34217c = gVar;
        this.f34218d = tf.a.a(new vf.g(this.f34215a, a10, gVar));
        this.f34219e = tf.a.a(new i(this.f34215a, this.f34216b, this.f34217c));
        this.f34220f = tf.a.a(new vf.b(this.f34215a, this.f34216b, this.f34217c));
        this.f34221g = tf.a.a(new vf.e(this.f34215a, this.f34216b, this.f34217c));
    }
}
