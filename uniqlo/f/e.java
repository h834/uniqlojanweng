package f;

import java.util.HashMap;

/* compiled from: ActivityResultRegistry.java */
/* loaded from: classes.dex */
public final class e extends c<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g.a f13432b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f13433c;

    public e(g gVar, String str, g.a aVar) {
        this.f13433c = gVar;
        this.f13431a = str;
        this.f13432b = aVar;
    }

    @Override // f.c
    public final void a(Object obj) {
        g gVar = this.f13433c;
        HashMap hashMap = gVar.f13438b;
        String str = this.f13431a;
        Integer num = (Integer) hashMap.get(str);
        g.a aVar = this.f13432b;
        if (num != null) {
            gVar.f13440d.add(str);
            try {
                gVar.b(num.intValue(), aVar, obj);
                return;
            } catch (Exception e10) {
                gVar.f13440d.remove(str);
                throw e10;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }
}
