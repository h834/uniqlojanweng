package ff;

import ff.c;
import org.json.JSONObject;

/* compiled from: DefaultSettingsJsonTransform.java */
/* loaded from: classes2.dex */
public final class a implements g {
    public static c b(dt.i iVar) {
        c.b bVar = new c.b(8);
        c.a aVar = new c.a(true, false, false);
        iVar.getClass();
        return new c(System.currentTimeMillis() + 3600000, bVar, aVar, 10.0d, 1.2d, 60);
    }

    @Override // ff.g
    public final c a(dt.i iVar, JSONObject jSONObject) {
        return b(iVar);
    }
}
