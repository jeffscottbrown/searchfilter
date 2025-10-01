package searchfilter

import grails.rest.RestfulController

class BandController extends RestfulController<Band> {

    BandService bandService

    static allowedMethods = [save: "POST", update: "PUT", delete: "DELETE"]

    BandController() {
        super(Band)
    }

    @Override
    protected List<Band> listAllResources(Map params) {
        Band.findAll {
            if(params.countryFilter) {
                country == params.countryFilter
            }
            if(params.genreFilter) {
                genre == params.genreFilter
            }
        }
    }
}
