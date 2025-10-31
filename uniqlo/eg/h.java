package eg;

import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.Map;

/* compiled from: ImageOnlyMessage.java */
/* loaded from: classes2.dex */
public final class h extends i {

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final g f12935d;

    /* renamed from: e, reason: collision with root package name */
    public final a f12936e;

    public h() {
        throw null;
    }

    public h(e eVar, g gVar, a aVar, Map map) {
        super(eVar, MessageType.IMAGE_ONLY, map);
        this.f12935d = gVar;
        this.f12936e = aVar;
    }

    @Override // eg.i
    @NonNull
    public final g a() {
        return this.f12935d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (hashCode() != hVar.hashCode()) {
            return false;
        }
        a aVar = hVar.f12936e;
        a aVar2 = this.f12936e;
        if ((aVar2 != null || aVar == null) && ((aVar2 == null || aVar2.equals(aVar)) && this.f12935d.equals(hVar.f12935d))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        a aVar = this.f12936e;
        if (aVar != null) {
            i10 = aVar.hashCode();
        } else {
            i10 = 0;
        }
        return this.f12935d.hashCode() + i10;
    }
}
