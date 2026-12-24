package p353wd;

import java.io.IOException;
import java.io.InputStream;
import p353wd.q;

/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<MessageType extends q> implements s<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f48259a = g.c();

    private MessageType e(MessageType messagetype) throws k {
        if (messagetype == null || messagetype.h()) {
            return messagetype;
        }
        throw f(messagetype).a().i(messagetype);
    }

    private w f(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).c() : new w(messagetype);
    }

    @Override // p353wd.s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType a(InputStream inputStream, g gVar) {
        return (MessageType) e(j(inputStream, gVar));
    }

    @Override // p353wd.s
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType b(InputStream inputStream, g gVar) {
        return (MessageType) e(k(inputStream, gVar));
    }

    @Override // p353wd.s
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType c(d dVar, g gVar) {
        return (MessageType) e(l(dVar, gVar));
    }

    public MessageType j(InputStream inputStream, g gVar) throws k {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            return (MessageType) k(new a.AbstractC0571a.C0572a(inputStream, e.B(i10, inputStream)), gVar);
        } catch (IOException e10) {
            throw new k(e10.getMessage());
        }
    }

    public MessageType k(InputStream inputStream, g gVar) throws k {
        e eVarG = e.g(inputStream);
        MessageType messagetypeD = d(eVarG, gVar);
        try {
            eVarG.a(0);
            return messagetypeD;
        } catch (k e10) {
            throw e10.i(messagetypeD);
        }
    }

    public MessageType l(d dVar, g gVar) throws k {
        e eVarV = dVar.v();
        MessageType messagetypeD = d(eVarV, gVar);
        try {
            eVarV.a(0);
            return messagetypeD;
        } catch (k e10) {
            throw e10.i(messagetypeD);
        }
    }
}
