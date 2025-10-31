package fe;

import android.content.Context;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements fg.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13776a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13777b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13778c;

    public /* synthetic */ d(Context context, String str) {
        this.f13777b = context;
        this.f13778c = str;
    }

    @Override // fg.b
    public final Object get() {
        int i10 = this.f13776a;
        Context context = this.f13777b;
        Object obj = this.f13778c;
        switch (i10) {
            case 0:
                f fVar = (f) obj;
                return new kg.a(context, fVar.f(), (nf.c) fVar.f13785d.a(nf.c.class));
            default:
                return new of.f(context, (String) obj);
        }
    }

    public /* synthetic */ d(f fVar, Context context) {
        this.f13778c = fVar;
        this.f13777b = context;
    }
}
