package dm;

import com.fastretailing.data.history.entity.SearchHistory;
import em.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistoryMapper.kt */
/* loaded from: classes2.dex */
public final class b0 implements w7.x<em.h, List<? extends SearchHistory>> {
    @Override // w7.x
    public final em.h a(List<? extends SearchHistory> list) {
        em.h hVar;
        g.a aVar;
        Iterator it;
        g.a aVar2;
        em.h hVar2;
        g.a aVar3;
        List<? extends SearchHistory> entity = list;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<? extends SearchHistory> list2 = entity;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            SearchHistory searchHistory = (SearchHistory) it2.next();
            long id2 = searchHistory.getId();
            em.i valueOf = em.i.valueOf(searchHistory.getType().name());
            String keyword = searchHistory.getKeyword();
            String url = searchHistory.getUrl();
            if (url == null) {
                url = "";
            }
            String str = url;
            long timestamp = searchHistory.getTimestamp();
            Integer genderId = searchHistory.getGenderId();
            String genderName = searchHistory.getGenderName();
            String genderKey = searchHistory.getGenderKey();
            if (genderName != null) {
                aVar = new g.a(genderId, genderName, genderKey);
            } else {
                aVar = null;
            }
            Integer classId = searchHistory.getClassId();
            String className = searchHistory.getClassName();
            String classKey = searchHistory.getClassKey();
            if (className != null) {
                it = it2;
                aVar2 = new g.a(classId, className, classKey);
            } else {
                it = it2;
                aVar2 = null;
            }
            Integer categoryId = searchHistory.getCategoryId();
            String categoryName = searchHistory.getCategoryName();
            if (categoryName != null) {
                hVar2 = hVar;
                aVar3 = new g.a(categoryId, categoryName, null);
            } else {
                hVar2 = hVar;
                aVar3 = null;
            }
            arrayList.add(new em.g(id2, valueOf, keyword, str, timestamp, aVar, aVar2, aVar3, searchHistory.getDepth()));
            it2 = it;
            hVar = hVar2;
        }
        return new em.h(arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<em.h> b(@NotNull List<? extends List<? extends SearchHistory>> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        throw a0.a.p((List) aVar, "entity", "The operation is not supported.");
    }
}
