package searchfilter

import grails.gorm.DetachedCriteria
import grails.gorm.services.Service
import grails.gorm.transactions.ReadOnly
import org.grails.datastore.mapping.query.Query
import org.hibernate.criterion.Order

@Service(Band)
abstract class BandService {

    abstract Band get(Serializable id)

    abstract List<Band> list(Map args)

    abstract Long count()

    abstract void delete(Serializable id)

    abstract Band save(Band band)

    abstract Band save(String name, String country, Genre genre)

    @ReadOnly
    List<String> listDistinctCountry() {
        new DetachedCriteria(Band)
                .distinct('country')
                .order(Query.Order.asc('country'))
                .list()
    }
}