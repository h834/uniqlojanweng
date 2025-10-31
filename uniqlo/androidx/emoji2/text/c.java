package androidx.emoji2.text;

import androidx.annotation.NonNull;
import androidx.emoji2.text.d;

/* compiled from: EmojiCompat.java */
/* loaded from: classes.dex */
public final class c extends d.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f3249a;

    public c(d.a aVar) {
        this.f3249a = aVar;
    }

    @Override // androidx.emoji2.text.d.h
    public final void a(Throwable th2) {
        this.f3249a.f3261a.d(th2);
    }

    @Override // androidx.emoji2.text.d.h
    public final void b(@NonNull h hVar) {
        d.a aVar = this.f3249a;
        aVar.f3260c = hVar;
        aVar.f3259b = new f(aVar.f3260c, new d.i(), aVar.f3261a.h);
        aVar.f3261a.e();
    }
}
