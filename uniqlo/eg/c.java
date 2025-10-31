package eg;

import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.Map;

/* compiled from: BannerMessage.java */
/* loaded from: classes2.dex */
public final class c extends i {

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final o f12918d;

    /* renamed from: e, reason: collision with root package name */
    public final o f12919e;

    /* renamed from: f, reason: collision with root package name */
    public final g f12920f;

    /* renamed from: g, reason: collision with root package name */
    public final a f12921g;

    @NonNull
    public final String h;

    public c() {
        throw null;
    }

    public c(e eVar, o oVar, o oVar2, g gVar, a aVar, String str, Map map) {
        super(eVar, MessageType.BANNER, map);
        this.f12918d = oVar;
        this.f12919e = oVar2;
        this.f12920f = gVar;
        this.f12921g = aVar;
        this.h = str;
    }

    @Override // eg.i
    public final g a() {
        return this.f12920f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (hashCode() != cVar.hashCode()) {
            return false;
        }
        o oVar = cVar.f12919e;
        o oVar2 = this.f12919e;
        if ((oVar2 == null && oVar != null) || (oVar2 != null && !oVar2.equals(oVar))) {
            return false;
        }
        g gVar = cVar.f12920f;
        g gVar2 = this.f12920f;
        if ((gVar2 == null && gVar != null) || (gVar2 != null && !gVar2.equals(gVar))) {
            return false;
        }
        a aVar = cVar.f12921g;
        a aVar2 = this.f12921g;
        if ((aVar2 != null || aVar == null) && ((aVar2 == null || aVar2.equals(aVar)) && this.f12918d.equals(cVar.f12918d) && this.h.equals(cVar.h))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12 = 0;
        o oVar = this.f12919e;
        if (oVar != null) {
            i10 = oVar.hashCode();
        } else {
            i10 = 0;
        }
        g gVar = this.f12920f;
        if (gVar != null) {
            i11 = gVar.hashCode();
        } else {
            i11 = 0;
        }
        a aVar = this.f12921g;
        if (aVar != null) {
            i12 = aVar.hashCode();
        }
        return this.h.hashCode() + this.f12918d.hashCode() + i10 + i11 + i12;
    }
}
